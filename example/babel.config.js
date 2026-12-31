const path = require('path');
const pkg = require('../package.json');

const root = path.resolve(__dirname, '..');
const src = path.join(root, pkg.source ? path.dirname(pkg.source) : 'src');

module.exports = function (api) {
  api.cache(true);

  return {
    presets: ['babel-preset-expo'],
    overrides: [
      {
        include: (filename) => Boolean(filename && filename.startsWith(src)),
        presets: [
          [
            require.resolve('react-native-builder-bob/babel-preset'),
            { supportsStaticESM: true },
          ],
        ],
      },
    ],
  };
};
